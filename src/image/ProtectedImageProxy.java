package image;

import model.AccessLevel;
import model.ImageMetadata;
import model.User;

public class ProtectedImageProxy implements Image {
    private Image targetImage;
    private User currentUser;

    public ProtectedImageProxy(Image targetImage) {
        this.targetImage = targetImage;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    @Override
    public void display() {
        if (!checkAccess("display")) {
            return;
        }

        logAccess("이미지 표시");
        targetImage.display();
    }

    @Override
    public void displayThumbnail() {
        // 썸네일은 권한 검사 없이 허용
        logAccess("썸네일 표시");
        targetImage.displayThumbnail();
    }

    @Override
    public ImageMetadata getMetadata() {
        // 메타데이터는 모든 사용자에게 허용
        return targetImage.getMetadata();
    }

    @Override
    public byte[] getImageData() {
        if (!checkAccess("download")) {
            throw new SecurityException("이미지 다운로드 권한이 없습니다.");
        }

        logAccess("이미지 데이터 다운로드");
        return targetImage.getImageData();
    }

    @Override
    public boolean isLoaded() {
        return targetImage.isLoaded();
    }

    private boolean checkAccess(String action) {
        if (currentUser == null) {
            System.out.println("❌ 접근 거부: 사용자가 로그인하지 않았습니다.");
            return false;
        }

        ImageMetadata metadata = targetImage.getMetadata();

        // 비공개 이미지 검사
        if (metadata.isPrivate() && !currentUser.getAccessLevel().equals(AccessLevel.ADMIN)) {
            System.out.println("❌ 접근 거부: 비공개 이미지입니다. (사용자: " + currentUser + ")");
            return false;
        }

        // 권한 레벨 검사
        if (!currentUser.getAccessLevel().canAccess(metadata.getRequiredLevel())) {
            System.out.println("❌ 접근 거부: 권한이 부족합니다. 필요 권한: " +
                    metadata.getRequiredLevel() + ", 사용자 권한: " +
                    currentUser.getAccessLevel());
            return false;
        }

        return true;
    }

    private void logAccess(String action) {
        String userInfo = currentUser != null ? currentUser.toString() : "익명";
        System.out.println("📋 접근 로그: " + userInfo + " - " + action +
                " (" + targetImage.getMetadata().getFilename() + ")");
    }
}