package hello.concertblog.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;


    @Column(unique = true, nullable = false, length = 50)
    private String nickname;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column
    private String password;

    @Column(length = 100)
    private String mostFavourite;

    @Column
    private String address;

    @Column
    private Integer age;

    @Column
    private String phone;

    @Column
    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @CreatedDate
    @Column
    private LocalDateTime createdAt;

    @Column
    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Board> boardList = new ArrayList<>();


    @Builder
    public User(String nickname, String email, String password, String mostFavourite, String address, Integer age, String phone, UserStatus status, Role role ) {
        this.nickname = nickname;
        this.email = email;
        this.password = password;
        this.mostFavourite = mostFavourite;
        this.address = address;
        this.age = age;
        this.phone = phone;
        this.status = status;
        this.role = role;
    }


    public static User createPendingOAuthUser(String nickname, String email) {
        return User.builder()
                .nickname(nickname)
                .email(email)
                .status(UserStatus.PENDING_PROFILE)
                .role(Role.USER)
                .build();
    }

    public void addBoard(Board board) {
        boardList.add(board);
        board.setUser(this);
    }

    public void removeBoard(Board board) {
        boardList.remove(board);
        board.setUser(null);
    }
}
