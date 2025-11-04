package gallery;

import image.*;
import model.ImageMetadata;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class ImageGallery {
    private List<Image> images;
    private User currentUser;

    public ImageGallery() {
        this.images = new ArrayList<>();
    }

    public void addImage(ImageMetadata metadata, boolean useProxy, boolean useProtection, boolean useCache) {
        Image image;

        // 기본 이미지 생성
        if (useProxy) {
            image = new ImageProxy(metadata);
        } else {
            image = new RealImage(metadata);
        }

        // Protection Proxy 적용
        if (useProtection) {
            ProtectedImageProxy protectedProxy = new ProtectedImageProxy(image);
            if (currentUser != null) {
                protectedProxy.setCurrentUser(currentUser);
            }
            image = protectedProxy;
        }

        // Cache Proxy 적용
        if (useCache) {
            image = new CachedImageProxy(image);
        }

        images.add(image);
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;

        // 기존 이미지들의 Protection Proxy에 사용자 정보 업데이트
        for (Image image : images) {
            updateUserInProxy(image, user);
        }
    }

    private void updateUserInProxy(Image image, User user) {
        // Proxy 체인에서 ProtectedImageProxy를 찾아서 사용자 설정
        if (image instanceof ProtectedImageProxy) {
            ((ProtectedImageProxy) image).setCurrentUser(user);
        } else if (image instanceof CachedImageProxy) {
            // CachedImageProxy 내부의 타겟이 ProtectedImageProxy일 수 있음
            // 실제 구현에서는 더 정교한 체인 탐색이 필요
        }
    }

    public void showThumbnails() {
        System.out.println("🖼️  갤러리 썸네일 보기:");
        for (int i = 0; i < images.size(); i++) {
            System.out.print((i + 1) + ". ");
            images.get(i).displayThumbnail();
        }
        System.out.println();
    }

    public void displayImage(int index) {
        if (index < 0 || index >= images.size()) {
            System.out.println("❌ 잘못된 이미지 인덱스: " + index);
            return;
        }

        System.out.println("=== 이미지 " + (index + 1) + " 표시 ===");
        images.get(index).display();
        System.out.println();
    }

    public void downloadImage(int index) {
        if (index < 0 || index >= images.size()) {
            System.out.println("❌ 잘못된 이미지 인덱스: " + index);
            return;
        }

        try {
            System.out.println("=== 이미지 " + (index + 1) + " 다운로드 ===");
            byte[] data = images.get(index).getImageData();
            System.out.println("✅ 다운로드 완료: " + (data.length / 1024) + "KB");
        } catch (SecurityException e) {
            System.out.println("❌ 다운로드 실패: " + e.getMessage());
        }
        System.out.println();
    }

    public void showGalleryStats() {
        System.out.println("=== 갤러리 통계 ===");
        System.out.println("총 이미지 수: " + images.size());

        long loadedCount = images.stream().mapToLong(img -> img.isLoaded() ? 1 : 0).sum();
        System.out.println("로딩된 이미지: " + loadedCount + "개");
        System.out.println("로딩 대기 중: " + (images.size() - loadedCount) + "개");

        String currentUserInfo = currentUser != null ? currentUser.toString() : "로그인하지 않음";
        System.out.println("현재 사용자: " + currentUserInfo);
        System.out.println();
    }
}