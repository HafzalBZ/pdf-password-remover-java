package io.github.hafzalbz;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public final class PdfPasswordRemover {
    private PdfPasswordRemover() {}

    public static byte[] decryptPdf(Path file, String password) throws IOException, InterruptedException {
        if (password.indexOf('\n') >= 0 || password.indexOf('\r') >= 0 || password.indexOf(0) >= 0) {
            throw new IllegalArgumentException("Invalid password format");
        }
        try (var engine = BundledEngine.extract()) {
            var process = new ProcessBuilder(engine.executable.toString(), "--warning-exit-0", "--password-file=-", "--decrypt",
                file.toAbsolutePath().toString(), "-").redirectError(ProcessBuilder.Redirect.DISCARD).start();
            try {
                try (var input = process.getOutputStream()) {
                    input.write((password + "\n").getBytes(StandardCharsets.UTF_8));
                }
                var output = process.getInputStream().readAllBytes();
                if (process.waitFor() != 0) throw new IOException("Unable to unlock PDF");
                return output;
            } finally {
                if (process.isAlive()) {
                    process.destroyForcibly();
                    process.waitFor();
                }
            }
        }
    }
}
