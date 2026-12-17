
package week_04;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.PublicKey;

/**
 * Kênh trao đổi giữa Alice và Bob bằng tệp trong data_lab4.
 *
 * A.pub, B.pub: Khóa công khai Base64.
 * A.txt, B.txt: Khóa DES 8 byte dạng HEX.
 *
 * Khóa riêng chỉ nằm trong bộ nhớ, không ghi ra tệp.
 */
public final class LocalExchange {

    public static final Path DIR = Path.of("data_lab4");

    private LocalExchange() {
    }

    /** Lấy đường dẫn đầy đủ của tệp. */
    public static String path(String name) {
        return DIR.resolve(name).toAbsolutePath().toString();
    }

    /** Lưu khóa công khai vào tệp. */
    public static void savePublicKey(
            String name, PublicKey key) throws Exception {

        Files.createDirectories(DIR);

        Files.writeString(
                DIR.resolve(name),
                CryptoUtil.toBase64(key.getEncoded()),
                StandardCharsets.UTF_8
        );
    }

    /** Đọc khóa công khai từ tệp. */
    public static PublicKey loadPublicKey(
            String name) throws Exception {

        Path p = DIR.resolve(name);

        if (!Files.exists(p)) {
            throw new IllegalStateException(
                    "Chưa có tệp " + p.toAbsolutePath()
                    + ". Bên kia phải bấm nút Generate trước."
            );
        }

        return CryptoUtil.importPublicKey(
                CryptoUtil.fromBase64(
                        Files.readString(
                                p,
                                StandardCharsets.UTF_8
                        )
                )
        );
    }

    /** Lưu nội dung văn bản vào tệp. */
    public static void saveText(
            String name, String text) throws Exception {

        Files.createDirectories(DIR);

        Files.writeString(
                DIR.resolve(name),
                text,
                StandardCharsets.UTF_8
        );
    }

    /** Đọc nội dung văn bản từ tệp. */
    public static String loadText(
            String name) throws Exception {

        Path p = DIR.resolve(name);

        if (!Files.exists(p)) {
            throw new IllegalStateException(
                    "Chưa có tệp " + p.toAbsolutePath()
                    + ". Hãy bấm Encrypt Secret Key "
                    + "ở form tương ứng."
            );
        }

        return Files.readString(
                p,
                StandardCharsets.UTF_8
        ).trim();
    }
}
