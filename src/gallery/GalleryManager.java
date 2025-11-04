package gallery;

import model.AccessLevel;
import model.ImageMetadata;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class GalleryManager {

    public static ImageGallery createSampleGallery() {
        ImageGallery gallery = new ImageGallery();

        // 다양한 접근 레벨의 이미지들 추가
        gallery.addImage(
                new ImageMetadata("public_photo.jpg", 512 * 1024, "JPEG", 1024, 768, AccessLevel.GUEST),
                true, true, true
        );

        gallery.addImage(
                new ImageMetadata("user_content.png", 1024 * 1024, "PNG", 1920, 1080, AccessLevel.USER),
                true, true, true
        );

        gallery.addImage(
                new ImageMetadata("premium_image.jpg", 2048 * 1024, "JPEG", 2560, 1440, AccessLevel.PREMIUM),
                true, true, true
        );

        ImageMetadata adminMetadata = new ImageMetadata("admin_only.png", 4096 * 1024, "PNG", 3840, 2160, AccessLevel.ADMIN);
        adminMetadata.setPrivate(true);
        gallery.addImage(adminMetadata, true, true, true);

        return gallery;
    }

    public static List<User> createSampleUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User("guest", AccessLevel.GUEST));
        users.add(new User("john", AccessLevel.USER));
        users.add(new User("premium_user", AccessLevel.PREMIUM));
        users.add(new User("admin", AccessLevel.ADMIN));
        return users;
    }
}