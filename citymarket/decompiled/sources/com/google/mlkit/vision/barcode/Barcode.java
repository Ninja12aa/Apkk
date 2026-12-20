package com.google.mlkit.vision.barcode;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.vision.barcode.internal.zzj;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class Barcode {
    public static final int FORMAT_ALL_FORMATS = 0;
    public static final int FORMAT_AZTEC = 4096;
    public static final int FORMAT_CODABAR = 8;
    public static final int FORMAT_CODE_128 = 1;
    public static final int FORMAT_CODE_39 = 2;
    public static final int FORMAT_CODE_93 = 4;
    public static final int FORMAT_DATA_MATRIX = 16;
    public static final int FORMAT_EAN_13 = 32;
    public static final int FORMAT_EAN_8 = 64;
    public static final int FORMAT_ITF = 128;
    public static final int FORMAT_PDF417 = 2048;
    public static final int FORMAT_QR_CODE = 256;
    public static final int FORMAT_UNKNOWN = -1;
    public static final int FORMAT_UPC_A = 512;
    public static final int FORMAT_UPC_E = 1024;
    public static final int TYPE_CALENDAR_EVENT = 11;
    public static final int TYPE_CONTACT_INFO = 1;
    public static final int TYPE_DRIVER_LICENSE = 12;
    public static final int TYPE_EMAIL = 2;
    public static final int TYPE_GEO = 10;
    public static final int TYPE_ISBN = 3;
    public static final int TYPE_PHONE = 4;
    public static final int TYPE_PRODUCT = 5;
    public static final int TYPE_SMS = 6;
    public static final int TYPE_TEXT = 7;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_URL = 8;
    public static final int TYPE_WIFI = 9;
    private final zzj zza;

    public static class Address {
        public static final int TYPE_HOME = 2;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WORK = 1;
        private final int zza;
        private final String[] zzb;

        @Retention(RetentionPolicy.CLASS)
        public @interface AddressType {
        }

        public Address(int i10, @RecentlyNonNull String[] strArr) {
            this.zza = i10;
            this.zzb = strArr;
        }

        public String[] getAddressLines() {
            return this.zzb;
        }

        @AddressType
        public int getType() {
            return this.zza;
        }
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface BarcodeFormat {
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface BarcodeValueType {
    }

    public static class CalendarDateTime {
        private final int zza;
        private final int zzb;
        private final int zzc;
        private final int zzd;
        private final int zze;
        private final int zzf;
        private final boolean zzg;
        private final String zzh;

        public CalendarDateTime(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
            this.zza = i10;
            this.zzb = i11;
            this.zzc = i12;
            this.zzd = i13;
            this.zze = i14;
            this.zzf = i15;
            this.zzg = z10;
            this.zzh = str;
        }

        public int getDay() {
            return this.zzc;
        }

        public int getHours() {
            return this.zzd;
        }

        public int getMinutes() {
            return this.zze;
        }

        public int getMonth() {
            return this.zzb;
        }

        @RecentlyNullable
        public String getRawValue() {
            return this.zzh;
        }

        public int getSeconds() {
            return this.zzf;
        }

        public int getYear() {
            return this.zza;
        }

        public boolean isUtc() {
            return this.zzg;
        }
    }

    public static class CalendarEvent {
        private final String zza;
        private final String zzb;
        private final String zzc;
        private final String zzd;
        private final String zze;
        private final CalendarDateTime zzf;
        private final CalendarDateTime zzg;

        public CalendarEvent(String str, String str2, String str3, String str4, String str5, CalendarDateTime calendarDateTime, CalendarDateTime calendarDateTime2) {
            this.zza = str;
            this.zzb = str2;
            this.zzc = str3;
            this.zzd = str4;
            this.zze = str5;
            this.zzf = calendarDateTime;
            this.zzg = calendarDateTime2;
        }

        @RecentlyNullable
        public String getDescription() {
            return this.zzb;
        }

        @RecentlyNullable
        public CalendarDateTime getEnd() {
            return this.zzg;
        }

        @RecentlyNullable
        public String getLocation() {
            return this.zzc;
        }

        @RecentlyNullable
        public String getOrganizer() {
            return this.zzd;
        }

        @RecentlyNullable
        public CalendarDateTime getStart() {
            return this.zzf;
        }

        @RecentlyNullable
        public String getStatus() {
            return this.zze;
        }

        @RecentlyNullable
        public String getSummary() {
            return this.zza;
        }
    }

    public static class ContactInfo {
        private final PersonName zza;
        private final String zzb;
        private final String zzc;
        private final List<Phone> zzd;
        private final List<Email> zze;
        private final List<String> zzf;
        private final List<Address> zzg;

        public ContactInfo(PersonName personName, String str, String str2, @RecentlyNonNull List<Phone> list, @RecentlyNonNull List<Email> list2, @RecentlyNonNull List<String> list3, @RecentlyNonNull List<Address> list4) {
            this.zza = personName;
            this.zzb = str;
            this.zzc = str2;
            this.zzd = list;
            this.zze = list2;
            this.zzf = list3;
            this.zzg = list4;
        }

        public List<Address> getAddresses() {
            return this.zzg;
        }

        public List<Email> getEmails() {
            return this.zze;
        }

        @RecentlyNullable
        public PersonName getName() {
            return this.zza;
        }

        @RecentlyNullable
        public String getOrganization() {
            return this.zzb;
        }

        public List<Phone> getPhones() {
            return this.zzd;
        }

        @RecentlyNullable
        public String getTitle() {
            return this.zzc;
        }

        public List<String> getUrls() {
            return this.zzf;
        }
    }

    public static class DriverLicense {
        private final String zza;
        private final String zzb;
        private final String zzc;
        private final String zzd;
        private final String zze;
        private final String zzf;
        private final String zzg;
        private final String zzh;
        private final String zzi;
        private final String zzj;
        private final String zzk;
        private final String zzl;
        private final String zzm;
        private final String zzn;

        public DriverLicense(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            this.zza = str;
            this.zzb = str2;
            this.zzc = str3;
            this.zzd = str4;
            this.zze = str5;
            this.zzf = str6;
            this.zzg = str7;
            this.zzh = str8;
            this.zzi = str9;
            this.zzj = str10;
            this.zzk = str11;
            this.zzl = str12;
            this.zzm = str13;
            this.zzn = str14;
        }

        @RecentlyNullable
        public String getAddressCity() {
            return this.zzg;
        }

        @RecentlyNullable
        public String getAddressState() {
            return this.zzh;
        }

        @RecentlyNullable
        public String getAddressStreet() {
            return this.zzf;
        }

        @RecentlyNullable
        public String getAddressZip() {
            return this.zzi;
        }

        @RecentlyNullable
        public String getBirthDate() {
            return this.zzm;
        }

        @RecentlyNullable
        public String getDocumentType() {
            return this.zza;
        }

        @RecentlyNullable
        public String getExpiryDate() {
            return this.zzl;
        }

        @RecentlyNullable
        public String getFirstName() {
            return this.zzb;
        }

        @RecentlyNullable
        public String getGender() {
            return this.zze;
        }

        @RecentlyNullable
        public String getIssueDate() {
            return this.zzk;
        }

        @RecentlyNullable
        public String getIssuingCountry() {
            return this.zzn;
        }

        @RecentlyNullable
        public String getLastName() {
            return this.zzd;
        }

        @RecentlyNullable
        public String getLicenseNumber() {
            return this.zzj;
        }

        @RecentlyNullable
        public String getMiddleName() {
            return this.zzc;
        }
    }

    public static class Email {
        public static final int TYPE_HOME = 2;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WORK = 1;
        private final int zza;
        private final String zzb;
        private final String zzc;
        private final String zzd;

        @Retention(RetentionPolicy.CLASS)
        public @interface FormatType {
        }

        public Email(int i10, String str, String str2, String str3) {
            this.zza = i10;
            this.zzb = str;
            this.zzc = str2;
            this.zzd = str3;
        }

        @RecentlyNullable
        public String getAddress() {
            return this.zzb;
        }

        @RecentlyNullable
        public String getBody() {
            return this.zzd;
        }

        @RecentlyNullable
        public String getSubject() {
            return this.zzc;
        }

        @FormatType
        public int getType() {
            return this.zza;
        }
    }

    public static class GeoPoint {
        private final double zza;
        private final double zzb;

        public GeoPoint(double d10, double d11) {
            this.zza = d10;
            this.zzb = d11;
        }

        public double getLat() {
            return this.zza;
        }

        public double getLng() {
            return this.zzb;
        }
    }

    public static class PersonName {
        private final String zza;
        private final String zzb;
        private final String zzc;
        private final String zzd;
        private final String zze;
        private final String zzf;
        private final String zzg;

        public PersonName(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.zza = str;
            this.zzb = str2;
            this.zzc = str3;
            this.zzd = str4;
            this.zze = str5;
            this.zzf = str6;
            this.zzg = str7;
        }

        @RecentlyNullable
        public String getFirst() {
            return this.zzd;
        }

        @RecentlyNullable
        public String getFormattedName() {
            return this.zza;
        }

        @RecentlyNullable
        public String getLast() {
            return this.zzf;
        }

        @RecentlyNullable
        public String getMiddle() {
            return this.zze;
        }

        @RecentlyNullable
        public String getPrefix() {
            return this.zzc;
        }

        @RecentlyNullable
        public String getPronunciation() {
            return this.zzb;
        }

        @RecentlyNullable
        public String getSuffix() {
            return this.zzg;
        }
    }

    public static class Phone {
        public static final int TYPE_FAX = 3;
        public static final int TYPE_HOME = 2;
        public static final int TYPE_MOBILE = 4;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WORK = 1;
        private final String zza;
        private final int zzb;

        @Retention(RetentionPolicy.CLASS)
        public @interface FormatType {
        }

        public Phone(String str, int i10) {
            this.zza = str;
            this.zzb = i10;
        }

        @RecentlyNullable
        public String getNumber() {
            return this.zza;
        }

        @FormatType
        public int getType() {
            return this.zzb;
        }
    }

    public static class Sms {
        private final String zza;
        private final String zzb;

        public Sms(String str, String str2) {
            this.zza = str;
            this.zzb = str2;
        }

        @RecentlyNullable
        public String getMessage() {
            return this.zza;
        }

        @RecentlyNullable
        public String getPhoneNumber() {
            return this.zzb;
        }
    }

    public static class UrlBookmark {
        private final String zza;
        private final String zzb;

        public UrlBookmark(String str, String str2) {
            this.zza = str;
            this.zzb = str2;
        }

        @RecentlyNullable
        public String getTitle() {
            return this.zza;
        }

        @RecentlyNullable
        public String getUrl() {
            return this.zzb;
        }
    }

    public static class WiFi {
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_WEP = 3;
        public static final int TYPE_WPA = 2;
        private final String zza;
        private final String zzb;
        private final int zzc;

        @Retention(RetentionPolicy.CLASS)
        public @interface EncryptionType {
        }

        public WiFi(String str, String str2, int i10) {
            this.zza = str;
            this.zzb = str2;
            this.zzc = i10;
        }

        @EncryptionType
        public int getEncryptionType() {
            return this.zzc;
        }

        @RecentlyNullable
        public String getPassword() {
            return this.zzb;
        }

        @RecentlyNullable
        public String getSsid() {
            return this.zza;
        }
    }

    public Barcode(zzj zzjVar) {
        this.zza = (zzj) Preconditions.checkNotNull(zzjVar);
    }

    @RecentlyNullable
    public Rect getBoundingBox() {
        return this.zza.zza();
    }

    @RecentlyNullable
    public CalendarEvent getCalendarEvent() {
        return this.zza.zzn();
    }

    @RecentlyNullable
    public ContactInfo getContactInfo() {
        return this.zza.zzo();
    }

    @RecentlyNullable
    public Point[] getCornerPoints() {
        return this.zza.zzb();
    }

    @RecentlyNullable
    public String getDisplayValue() {
        return this.zza.zze();
    }

    @RecentlyNullable
    public DriverLicense getDriverLicense() {
        return this.zza.zzp();
    }

    @RecentlyNullable
    public Email getEmail() {
        return this.zza.zzh();
    }

    @BarcodeFormat
    public int getFormat() {
        int zzf = this.zza.zzf();
        if (zzf > 4096 || zzf == 0) {
            return -1;
        }
        return zzf;
    }

    @RecentlyNullable
    public GeoPoint getGeoPoint() {
        return this.zza.zzm();
    }

    @RecentlyNullable
    public Phone getPhone() {
        return this.zza.zzi();
    }

    @RecentlyNullable
    public byte[] getRawBytes() {
        byte[] zzd = this.zza.zzd();
        if (zzd != null) {
            return Arrays.copyOf(zzd, zzd.length);
        }
        return null;
    }

    @RecentlyNullable
    public String getRawValue() {
        return this.zza.zzc();
    }

    @RecentlyNullable
    public Sms getSms() {
        return this.zza.zzj();
    }

    @RecentlyNullable
    public UrlBookmark getUrl() {
        return this.zza.zzl();
    }

    @BarcodeValueType
    public int getValueType() {
        return this.zza.zzg();
    }

    @RecentlyNullable
    public WiFi getWifi() {
        return this.zza.zzk();
    }
}
