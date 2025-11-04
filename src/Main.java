import gallery.GalleryManager;
import image.*;
import model.AccessLevel;
import model.ImageMetadata;
import model.User;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        demonstrateVirtualProxy();

//        demonstrateProtectionProxy();

        demonstrateCacheProxy();
    }

    private static void demonstrateVirtualProxy() {
        System.out.println("=== 1. Virtual Proxy 데모 ===");

        ImageMetadata metadata = new ImageMetadata(
                "large_photo.jpg",
                5 * 1024 * 1024,
                "JPEG",
                4000,
                3000, AccessLevel.USER
        );

        Image imageProxy = new ImageProxy(metadata);

        System.out.println("프록시 생성됨. 실제 이미지 로딩 여부: " + imageProxy.isLoaded());
        System.out.println("메타데이터: " + imageProxy.getMetadata());
        imageProxy.displayThumbnail();
        System.out.println("실제 이미지 로딩 여부: " + imageProxy.isLoaded());

        imageProxy.display();
        System.out.println("실제 이미지 로딩 여부: " + imageProxy.isLoaded());
    }

    private static void demonstrateProtectionProxy() {
        System.out.println("=== 2. Protection Proxy 데모 ===");

        ImageMetadata premiumMetadata = new ImageMetadata("premium_content.jpg", 2 * 1024 * 1024,
                "JPEG", 2048, 1536, AccessLevel.PREMIUM);
        premiumMetadata.setPrivate(true);

        Image realImage = new RealImage(premiumMetadata);
        ProtectedImageProxy protectedProxy = new ProtectedImageProxy(realImage);

        // 다양한 사용자로 접근 테스트
        List<User> users = GalleryManager.createSampleUsers();

        for (User user : users) {
            System.out.println("--- " + user + " 사용자 테스트 ---");
            protectedProxy.setCurrentUser(user);

            // 썸네일 보기 (모든 사용자 허용)
            protectedProxy.displayThumbnail();

            // 이미지 표시 시도
            protectedProxy.display();

            // 다운로드 시도
            try {
                protectedProxy.getImageData();
                System.out.println("✅ 다운로드 성공");
            } catch (SecurityException e) {
                System.out.println("❌ 다운로드 실패: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private static void demonstrateCacheProxy() {
        System.out.println("=== 3. Cache Proxy 데모 ===");

        ImageMetadata metadata = new ImageMetadata("cached_image.jpg", 1024 * 1024,
                "JPEG", 1600, 1200, AccessLevel.USER);

        Image realImage = new RealImage(metadata);
        CachedImageProxy cachedProxy = new CachedImageProxy(realImage);

        // 첫 번째 접근 (캐시 미스)
        System.out.println("--- 첫 번째 접근 ---");
        cachedProxy.display();
        cachedProxy.getImageData();

        // 두 번째 접근 (캐시 히트)
        System.out.println("--- 두 번째 접근 ---");
        cachedProxy.display();
        cachedProxy.getImageData();

        // 캐시 통계 확인
        CachedImageProxy.showCacheStats();

        // 캐시 클리어
        CachedImageProxy.clearCache();
        System.out.println();
    }
}