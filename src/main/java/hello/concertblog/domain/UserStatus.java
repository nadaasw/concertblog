package hello.concertblog.domain;

public enum UserStatus {
    PENDING_PROFILE,
    ACTIVE,
    BANNED;

    public boolean canWrite() {
        return this == ACTIVE;
    }
    public boolean canRead() {
        return this == ACTIVE || this == PENDING_PROFILE;
    }

    public boolean canReply(){
        return this == ACTIVE;
    }
    public boolean canChat(){
        return this == ACTIVE;
    }
}
