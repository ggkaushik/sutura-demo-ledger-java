package com.example.ledger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Ledger endpoints (demo; intentionally vulnerable). */
@RestController
public class LedgerController {
    private static final String EXPORT_DIR = System.getProperty("ledger.exports", "/srv/exports");
    private final JdbcTemplate jdbc;

    public LedgerController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Query text is built from request input.
    @GetMapping("/entries")
    public List<Map<String, Object>> entries(@RequestParam String account) {
        return jdbc.queryForList("SELECT id, amount FROM entries WHERE account = '" + account + "'");
    }

    // The requested name is joined to the export directory without a containment check.
    @GetMapping("/exports")
    public byte[] export(@RequestParam String name) throws IOException {
        return Files.readAllBytes(new File(EXPORT_DIR, name).toPath());
    }

    // A shell command is built from request input.
    @PostMapping("/close-period")
    public int closePeriod(@RequestParam String period) throws Exception {
        Process p = new ProcessBuilder("sh", "-c", "tar -czf /tmp/close.tgz /srv/ledger/" + period).start();
        return p.waitFor();
    }

    // After sign-in the user is sent wherever `next` points.
    @GetMapping("/signed-in")
    public void signedIn(@RequestParam String next, HttpServletResponse response) throws IOException {
        response.sendRedirect(next);
    }
}
