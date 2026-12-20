package com.google.common.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
public final class Hashing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20902a = (int) System.currentTimeMillis();

    public enum ChecksumType implements i<Checksum> {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.hash.Hashing.ChecksumType, com.google.common.base.A
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.hash.Hashing.ChecksumType, com.google.common.base.A
            public Checksum get() {
                return new Adler32();
            }
        };

        public final h hashFunction;

        ChecksumType(String str) {
            this.hashFunction = new e(this, 32, str);
        }

        @Override // com.google.common.base.A
        public abstract /* synthetic */ Object get();
    }

    private Hashing() {
    }
}
