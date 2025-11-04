package model;

public enum AccessLevel {
    GUEST(1),    // 공개 이미지만 볼 수 있음
    USER(2),     // 일반 이미지까지 볼 수 있음
    PREMIUM(3),  // 프리미엄 이미지까지 볼 수 있음
    ADMIN(4);    // 모든 이미지를 볼 수 있음

    private final int level;

    AccessLevel(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean canAccess(AccessLevel required) {
        return this.level >= required.level;
    }
}