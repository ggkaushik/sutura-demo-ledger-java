package com.example.ledger;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.URL;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.Document;

/** Statement import endpoints (demo; intentionally vulnerable). */
@RestController
public class ImportController {

    // XML statements are parsed with external entities enabled (the default).
    @PostMapping("/import/xml")
    public String importXml(@RequestBody String xml) throws Exception {
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes("UTF-8")));
        return doc.getDocumentElement().getTextContent();
    }

    // Serialized Java objects from the client are deserialized directly.
    @PostMapping("/import/batch")
    public String importBatch(@RequestBody byte[] body) throws Exception {
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(body))) {
            return String.valueOf(in.readObject());
        }
    }

    // The server fetches any URL the caller supplies.
    @GetMapping("/import/remote")
    public int importRemote(@RequestParam String url) throws Exception {
        try (InputStream in = new URL(url).openStream()) {
            return in.readAllBytes().length;
        }
    }

    // Account numbers are "protected" with DES and fingerprinted with MD5.
    static byte[] protect(String accountNumber, byte[] key) throws Exception {
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "DES"));
        return cipher.doFinal(accountNumber.getBytes("UTF-8"));
    }

    static byte[] fingerprint(String accountNumber) throws Exception {
        return MessageDigest.getInstance("MD5").digest(accountNumber.getBytes("UTF-8"));
    }
}
