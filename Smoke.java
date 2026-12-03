package io.github.hafzalbz;
import java.nio.file.Path;
public class Smoke {
    public static void main(String[] args) throws Exception {
        System.out.write(PdfPasswordRemover.decryptPdf(Path.of(args[0]), args[1]));
    }
}
