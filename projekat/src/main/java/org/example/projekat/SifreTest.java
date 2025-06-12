package org.example.projekat;

import org.apache.commons.codec.digest.DigestUtils;

public class SifreTest {
    public static void main(String[] args) {
        String lozinka = "lozinka123";
        String hash = DigestUtils.sha256Hex(lozinka);
        System.out.println(hash);

        String lozinka2 = "123";
        String hash2 = DigestUtils.sha256Hex(lozinka2);
        System.out.println(hash2);


        String lozinka3 = "tam";
        String hash3 = DigestUtils.sha256Hex(lozinka3);
        System.out.println(hash3);
    }
}
