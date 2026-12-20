package HTTPClient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

/* loaded from: classes.dex */
class t0 implements d {
    t0() {
    }

    private static void b(boolean z10) {
        String[] strArr;
        String property = System.getProperty("os.name");
        if (property.equalsIgnoreCase("Windows 95") || property.equalsIgnoreCase("Windows NT")) {
            strArr = new String[2];
            strArr[0] = "echo";
            strArr[1] = z10 ? "on" : "off";
        } else if (property.equalsIgnoreCase("Windows") || property.equalsIgnoreCase("16-bit Windows") || property.equalsIgnoreCase("OS/2") || property.equalsIgnoreCase("Mac OS") || property.equalsIgnoreCase("MacOS")) {
            strArr = null;
        } else if (property.equalsIgnoreCase("OpenVMS") || property.equalsIgnoreCase("VMS")) {
            strArr = new String[1];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SET TERMINAL ");
            sb2.append(z10 ? "/ECHO" : "/NOECHO");
            strArr[0] = sb2.toString();
        } else {
            strArr = new String[3];
            strArr[0] = "/bin/sh";
            strArr[1] = "-c";
            StringBuilder sb3 = new StringBuilder();
            sb3.append("stty ");
            sb3.append(z10 ? "echo" : "-echo");
            sb3.append(" < /dev/tty");
            strArr[2] = sb3.toString();
        }
        if (strArr != null) {
            try {
                Runtime.getRuntime().exec(strArr).waitFor();
            } catch (Exception unused) {
            }
        }
    }

    @Override // HTTPClient.d
    public h0 a(c cVar, boolean z10) {
        PrintStream printStream;
        String sb2;
        if (cVar.w().equalsIgnoreCase("SOCKS5")) {
            printStream = System.out;
            printStream.println("Enter username and password for SOCKS server on host " + cVar.s());
            sb2 = "Authentication Method: username/password";
        } else {
            printStream = System.out;
            printStream.println("Enter username and password for realm `" + cVar.v() + "' on host " + cVar.s() + ":" + cVar.u());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Authentication Scheme: ");
            sb3.append(cVar.w());
            sb2 = sb3.toString();
        }
        printStream.println(sb2);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        PrintStream printStream2 = System.out;
        printStream2.print("Username: ");
        printStream2.flush();
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null && readLine.length() != 0) {
                b(false);
                printStream2.print("Password: ");
                printStream2.flush();
                String readLine2 = bufferedReader.readLine();
                printStream2.println();
                b(true);
                if (readLine2 == null) {
                    return null;
                }
                return new h0(readLine, readLine2);
            }
        } catch (IOException unused) {
        }
        return null;
    }
}
