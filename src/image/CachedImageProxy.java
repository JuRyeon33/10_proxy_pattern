package image;

import model.ImageMetadata;

import java.util.HashMap;
import java.util.Map;

public class CachedImageProxy implements Image {
    private Image targetImage;
    private static Map<String, byte[]> imageCache = new HashMap<>();
    private static Map<String, Boolean> displayCache = new HashMap<>();

    public CachedImageProxy(Image targetImage) {
        this.targetImage = targetImage;
    }

    @Override
    public void display() {
        String cacheKey = "display_" + getMetadata().getFilename();

        if (displayCache.containsKey(cacheKey)) {
            System.out.println("💾 캐시에서 이미지 표시: " + getMetadata().getFilename());
            System.out.println("🖼️  이미지 표시: " + getMetadata().getFilename() +
                    " (캐시된 버전)");
        } else {
            System.out.println("💾 캐시 미스 - 원본에서 로딩");
            targetImage.display();
            displayCache.put(cacheKey, true);
        }
    }

    @Override
    public void displayThumbnail() {
        // 썸네일은 항상 빠르므로 캐싱하지 않음
        targetImage.displayThumbnail();
    }

    @Override
    public ImageMetadata getMetadata() {
        return targetImage.getMetadata();
    }

    @Override
    public byte[] getImageData() {
        String filename = getMetadata().getFilename();

        // 캐시 확인
        if (imageCache.containsKey(filename)) {
            System.out.println("💾 캐시에서 이미지 데이터 반환: " + filename);
            return imageCache.get(filename).clone();
        }

        // 캐시 미스 - 원본에서 로딩 후 캐시에 저장
        System.out.println("💾 캐시 미스 - 원본에서 데이터 로딩");
        byte[] imageData = targetImage.getImageData();
        imageCache.put(filename, imageData.clone());

        System.out.println("💾 이미지 데이터 캐시에 저장: " + filename);
        return imageData;
    }

    @Override
    public boolean isLoaded() {
        return targetImage.isLoaded();
    }

    // 캐시 관리 메서드들
    public static void clearCache() {
        imageCache.clear();
        displayCache.clear();
        System.out.println("💾 모든 캐시 삭제됨");
    }

    public static void showCacheStats() {
        System.out.println("💾 캐시 통계:");
        System.out.println("  - 이미지 데이터 캐시: " + imageCache.size() + "개");
        System.out.println("  - 디스플레이 캐시: " + displayCache.size() + "개");

        long totalCacheSize = imageCache.values().stream()
                .mapToLong(data -> data.length)
                .sum();
        System.out.println("  - 총 캐시 크기: " + (totalCacheSize / 1024) + "KB");
    }
}