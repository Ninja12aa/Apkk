package com.genexus.android.core.activities;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothSocket;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import org.apache.commons.io.IOUtils;
import y2.e;
import y3.f1;

@SuppressLint({"MissingPermission"})
/* loaded from: classes.dex */
public class BTDeviceListActivity extends Activity {

    /* renamed from: e, reason: collision with root package name */
    private static BluetoothAdapter f6507e;

    /* renamed from: f, reason: collision with root package name */
    private static y2.e f6508f;

    /* renamed from: g, reason: collision with root package name */
    private static ArrayList f6509g;

    /* renamed from: h, reason: collision with root package name */
    private static final UUID f6510h = UUID.fromString("8ce255c0-200a-11e0-ac64-0800200c9a66");

    /* renamed from: i, reason: collision with root package name */
    private static BluetoothDevice f6511i = null;

    /* renamed from: a, reason: collision with root package name */
    private BluetoothSocket f6512a = null;

    /* renamed from: b, reason: collision with root package name */
    private final View.OnClickListener f6513b = new a();

    /* renamed from: c, reason: collision with root package name */
    private final BroadcastReceiver f6514c = new b();

    /* renamed from: d, reason: collision with root package name */
    private final e.b f6515d = new e.b() { // from class: com.genexus.android.core.activities.q
        @Override // y2.e.b
        public final void a(int i10) {
            BTDeviceListActivity.this.q(i10);
        }
    };

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BTDeviceListActivity.this.setResult(0, new Intent());
            BTDeviceListActivity.this.finish();
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.FOUND".equals(intent.getAction())) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) f1.g(intent, "android.bluetooth.device.extra.DEVICE", BluetoothDevice.class);
                if (BTDeviceListActivity.f6509g == null) {
                    ArrayList unused = BTDeviceListActivity.f6509g = new ArrayList();
                }
                if (!BTDeviceListActivity.this.l(bluetoothDevice.getBluetoothClass().getMajorDeviceClass()) || BTDeviceListActivity.f6509g.contains(bluetoothDevice)) {
                    return;
                }
                BTDeviceListActivity.f6509g.add(bluetoothDevice);
                BTDeviceListActivity.f6508f.b(bluetoothDevice.getName() + IOUtils.LINE_SEPARATOR_UNIX + bluetoothDevice.getAddress() + IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
    }

    public static BluetoothSocket i(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice.createRfcommSocketToServiceRecord(bluetoothDevice.getUuids()[0].getUuid());
    }

    private void j() {
        try {
            BluetoothSocket bluetoothSocket = this.f6512a;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
                this.f6512a = null;
            }
            BluetoothAdapter bluetoothAdapter = f6507e;
            if (bluetoothAdapter != null) {
                bluetoothAdapter.cancelDiscovery();
            }
            ArrayList arrayList = f6509g;
            if (arrayList != null) {
                arrayList.clear();
                f6509g = null;
            }
            y2.e eVar = f6508f;
            if (eVar != null) {
                eVar.c();
                f6508f = null;
            }
        } catch (IOException unused) {
        }
    }

    public static BluetoothDevice k() {
        return f6511i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(int i10) {
        return i10 == 256 || i10 == 768 || i10 == 1280 || i10 == 7936 || i10 == 0;
    }

    private int m() {
        j();
        BluetoothAdapter adapter = ((BluetoothManager) getSystemService("bluetooth")).getAdapter();
        f6507e = adapter;
        if (adapter == null) {
            Toast.makeText(getApplicationContext(), "Bluetooth not supported!!", 1).show();
            return -1;
        }
        if (adapter.isDiscovering()) {
            f6507e.cancelDiscovery();
        }
        y2.e eVar = new y2.e(this);
        f6508f = eVar;
        eVar.f(this.f6515d);
        RecyclerView recyclerView = (RecyclerView) findViewById(i2.t.M);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(f6508f);
        try {
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 312);
            Toast.makeText(getApplicationContext(), "Getting all available Bluetooth Devices", 0).show();
            return 0;
        } catch (ActivityNotFoundException unused) {
            return -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        Toast.makeText(getApplicationContext(), "Failed to connect to device", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        Toast.makeText(getApplicationContext(), "Cannot establish connection", 0).show();
        f6507e.startDiscovery();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i10) {
        Runnable runnable;
        try {
            try {
            } catch (IOException unused) {
                runOnUiThread(new Runnable() { // from class: com.genexus.android.core.activities.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        BTDeviceListActivity.this.o();
                    }
                });
                try {
                    this.f6512a.close();
                } catch (IOException unused2) {
                }
                this.f6512a = null;
                runnable = new Runnable() { // from class: com.genexus.android.core.activities.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        BTDeviceListActivity.this.finish();
                    }
                };
            }
            if (((BluetoothDevice) f6509g.get(i10)).fetchUuidsWithSdp() && ((BluetoothDevice) f6509g.get(i10)).getUuids() != null) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) f6509g.get(i10);
                f6511i = bluetoothDevice;
                this.f6512a = i(bluetoothDevice);
                setResult(-1);
                runnable = new Runnable() { // from class: com.genexus.android.core.activities.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        BTDeviceListActivity.this.finish();
                    }
                };
                runOnUiThread(runnable);
            }
            runOnUiThread(new Runnable() { // from class: com.genexus.android.core.activities.s
                @Override // java.lang.Runnable
                public final void run() {
                    BTDeviceListActivity.this.n();
                }
            });
            runnable = new Runnable() { // from class: com.genexus.android.core.activities.t
                @Override // java.lang.Runnable
                public final void run() {
                    BTDeviceListActivity.this.finish();
                }
            };
            runOnUiThread(runnable);
        } catch (Throwable th) {
            runOnUiThread(new Runnable() { // from class: com.genexus.android.core.activities.t
                @Override // java.lang.Runnable
                public final void run() {
                    BTDeviceListActivity.this.finish();
                }
            });
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(final int i10) {
        BluetoothAdapter bluetoothAdapter = f6507e;
        if (bluetoothAdapter == null) {
            return;
        }
        if (bluetoothAdapter.isDiscovering()) {
            f6507e.cancelDiscovery();
        }
        Toast.makeText(getApplicationContext(), "Connecting to " + ((BluetoothDevice) f6509g.get(i10)).getName() + "," + ((BluetoothDevice) f6509g.get(i10)).getAddress(), 0).show();
        n5.p.e(new Runnable() { // from class: com.genexus.android.core.activities.r
            @Override // java.lang.Runnable
            public final void run() {
                BTDeviceListActivity.this.p(i10);
            }
        });
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 312 && i11 == -1) {
            Set<BluetoothDevice> bondedDevices = f6507e.getBondedDevices();
            if (bondedDevices.size() > 0) {
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    if (!bondedDevices.contains(bluetoothDevice)) {
                        f6509g.add(bluetoothDevice);
                        f6508f.b(bluetoothDevice.getName() + IOUtils.LINE_SEPARATOR_UNIX + bluetoothDevice.getAddress());
                    }
                }
            }
        }
        f6507e.startDiscovery();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle(i2.w.f29168e);
        setContentView(i2.u.f29131a);
        if (m() != 0) {
            finish();
            return;
        }
        registerReceiver(this.f6514c, new IntentFilter("android.bluetooth.device.action.FOUND"));
        ((Button) findViewById(i2.t.f29122u)).setOnClickListener(this.f6513b);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.add(0, 1, 0, "Refresh Scanning");
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        super.onOptionsItemSelected(menuItem);
        if (menuItem.getItemId() == 1) {
            m();
        }
        return true;
    }
}
