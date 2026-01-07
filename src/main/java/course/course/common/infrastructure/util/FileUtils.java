package course.course.common.infrastructure.util;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;

@Service
public class FileUtils {

    public String saveProductImage(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Archivo de imagen requerido");
        }

        try (InputStream inputStream = file.getInputStream()) {

            String fileName = StringUtils.cleanPath(
                    Objects.requireNonNull(file.getOriginalFilename())
            );

            if (fileName.isBlank()) {
                throw new IllegalArgumentException("Nombre de archivo inválido");
            }

            String uniqueFileName = UUID.randomUUID() + "-" + fileName;

            Path path = Path.of(System.getProperty("user.dir"), "uploads", "products");
            Files.createDirectories(path);

            Files.copy(
                    inputStream,
                    path.resolve(uniqueFileName),
                    StandardCopyOption.REPLACE_EXISTING
            );

            return uniqueFileName;

        } catch (Exception e) {
            throw new RuntimeException("Error al subir archivo", e);
        }
    }
}

