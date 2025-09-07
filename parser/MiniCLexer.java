package parser;

import java.io.InputStream;
import java.util.List;
import java.util.ArrayList;

public class MiniCLexer {
    private InputStream input;

    public MiniCLexer(InputStream input) {
        this.input = input;
    }

    public List<String> tokenize() {
        List<String> tokens = new ArrayList<>();
        // اینجا می‌توانی توکن‌ها را ساده شبیه‌سازی یا دستی اضافه کنی
        return tokens;
    }
}
