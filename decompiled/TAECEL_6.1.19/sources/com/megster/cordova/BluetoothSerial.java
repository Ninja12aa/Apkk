package com.megster.cordova;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.integrity.IntegrityManager;
import java.util.Iterator;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class BluetoothSerial extends CordovaPlugin {
    private static final String ACCESS_COARSE_LOCATION = "android.permission.ACCESS_COARSE_LOCATION";
    private static final String ACCESS_FINE_LOCATION = "android.permission.ACCESS_FINE_LOCATION";
    private static final String AVAILABLE = "available";
    private static final String BLUETOOTH_ADMIN = "android.permission.BLUETOOTH_ADMIN";
    private static final String BLUETOOTH_ADVERTISE = "android.permission.BLUETOOTH_ADVERTISE";
    private static final String BLUETOOTH_CONNECT = "android.permission.BLUETOOTH_CONNECT";
    private static final String BLUETOOTH_SCAN = "android.permission.BLUETOOTH_SCAN";
    private static final int CHECK_PERMISSIONS_REQ_CODE_ACCESS_COARSE_LOCATION = 7;
    private static final int CHECK_PERMISSIONS_REQ_CODE_ACCESS_FINE_LOCATION = 6;
    private static final int CHECK_PERMISSIONS_REQ_CODE_BLUETOOTH_ADVERTISE = 5;
    private static final int CHECK_PERMISSIONS_REQ_CODE_BLUETOOTH_CONNECT = 3;
    private static final int CHECK_PERMISSIONS_REQ_CODE_BLUETOOTH_SCAN = 4;
    private static final String CLEAR = "clear";
    private static final String CLEAR_DEVICE_DISCOVERED_LISTENER = "clearDeviceDiscoveredListener";
    private static final String CONNECT = "connect";
    private static final String CONNECT_INSECURE = "connectInsecure";
    private static final boolean D = true;
    public static final String DEVICE_NAME = "device_name";
    private static final String DISCONNECT = "disconnect";
    private static final String DISCOVER_UNPAIRED = "discoverUnpaired";
    private static final String ENABLE = "enable";
    private static final String IS_CONNECTED = "isConnected";
    private static final String IS_ENABLED = "isEnabled";
    private static final String LIST = "list";
    public static final int MESSAGE_DEVICE_NAME = 4;
    public static final int MESSAGE_READ = 2;
    public static final int MESSAGE_READ_RAW = 6;
    public static final int MESSAGE_STATE_CHANGE = 1;
    public static final int MESSAGE_TOAST = 5;
    public static final int MESSAGE_WRITE = 3;
    private static final String READ = "read";
    private static final String READ_UNTIL = "readUntil";
    private static final int REQUEST_ENABLE_BLUETOOTH = 1;
    private static final String SETTINGS = "showBluetoothSettings";
    private static final String SET_DEVICE_DISCOVERED_LISTENER = "setDeviceDiscoveredListener";
    private static final String SET_DISCOVERABLE = "setDiscoverable";
    private static final String SET_NAME = "setName";
    private static final String SUBSCRIBE = "subscribe";
    private static final String SUBSCRIBE_RAW = "subscribeRaw";
    private static final String TAG = "BluetoothSerial";
    public static final String TOAST = "toast";
    private static final String UNSUBSCRIBE = "unsubscribe";
    private static final String UNSUBSCRIBE_RAW = "unsubscribeRaw";
    private static final String WRITE = "write";
    private BluetoothAdapter bluetoothAdapter;
    private BluetoothSerialService bluetoothSerialService;
    private CallbackContext connectCallback;
    private CallbackContext dataAvailableCallback;
    private String delimiter;
    private CallbackContext deviceDiscoveredCallback;
    private CallbackContext enableBluetoothCallback;
    private CallbackContext permissionCallbackContext;
    private String permissionGrantedExecuteAction;
    private CordovaArgs permissionGrantedExecuteArgs;
    private CallbackContext rawDataAvailableCallback;
    StringBuffer buffer = new StringBuffer();
    private final Handler mHandler = new Handler() { // from class: com.megster.cordova.BluetoothSerial.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Log.i(BluetoothSerial.TAG, "MESSAGE_STATE_CHANGE: " + message.arg1);
                int i2 = message.arg1;
                if (i2 == 0) {
                    Log.i(BluetoothSerial.TAG, "BluetoothSerialService.STATE_NONE");
                    return;
                }
                if (i2 == 1) {
                    Log.i(BluetoothSerial.TAG, "BluetoothSerialService.STATE_LISTEN");
                    return;
                }
                if (i2 == 2) {
                    Log.i(BluetoothSerial.TAG, "BluetoothSerialService.STATE_CONNECTING");
                    return;
                } else {
                    if (i2 != 3) {
                        return;
                    }
                    Log.i(BluetoothSerial.TAG, "BluetoothSerialService.STATE_CONNECTED");
                    BluetoothSerial.this.notifyConnectionSuccess();
                    return;
                }
            }
            if (i == 2) {
                BluetoothSerial.this.buffer.append((String) message.obj);
                if (BluetoothSerial.this.dataAvailableCallback != null) {
                    BluetoothSerial.this.sendDataToSubscriber();
                    return;
                }
                return;
            }
            if (i == 4) {
                Log.i(BluetoothSerial.TAG, message.getData().getString(BluetoothSerial.DEVICE_NAME));
                return;
            }
            if (i != 5) {
                if (i == 6 && BluetoothSerial.this.rawDataAvailableCallback != null) {
                    BluetoothSerial.this.sendRawDataToSubscriber((byte[]) message.obj);
                    return;
                }
                return;
            }
            BluetoothSerial.this.notifyConnectionLost(message.getData().getString(BluetoothSerial.TOAST));
        }
    };

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, CordovaArgs cordovaArgs, CallbackContext callbackContext) throws JSONException {
        boolean z;
        boolean z2;
        LOG.d(TAG, "action = " + str);
        if (this.bluetoothAdapter == null) {
            this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        }
        if (this.bluetoothSerialService == null) {
            this.bluetoothSerialService = new BluetoothSerialService(this.mHandler);
        }
        boolean z3 = true;
        boolean z4 = false;
        if (str.equals(LIST)) {
            if (Build.VERSION.SDK_INT >= 31) {
                if (this.cordova.hasPermission(BLUETOOTH_CONNECT) && this.cordova.hasPermission(BLUETOOTH_SCAN)) {
                    listBondedDevices(callbackContext);
                } else {
                    if (!this.cordova.hasPermission(BLUETOOTH_CONNECT)) {
                        LOG.d("RP", "ask permission: android.permission.BLUETOOTH_CONNECT");
                        this.permissionGrantedExecuteAction = str;
                        this.permissionGrantedExecuteArgs = cordovaArgs;
                        this.permissionCallbackContext = callbackContext;
                        this.cordova.requestPermission(this, 3, BLUETOOTH_CONNECT);
                    } else if (!this.cordova.hasPermission(BLUETOOTH_SCAN)) {
                        LOG.d("RP", "ask permission: android.permission.BLUETOOTH_SCAN");
                        this.permissionGrantedExecuteAction = str;
                        this.permissionGrantedExecuteArgs = cordovaArgs;
                        this.permissionCallbackContext = callbackContext;
                        this.cordova.requestPermission(this, 4, BLUETOOTH_SCAN);
                    }
                    z3 = false;
                }
            } else {
                listBondedDevices(callbackContext);
            }
            z4 = true;
        } else {
            if (str.equals(CONNECT)) {
                connect(cordovaArgs, true, callbackContext);
            } else if (str.equals(CONNECT_INSECURE)) {
                connect(cordovaArgs, false, callbackContext);
            } else if (str.equals(DISCONNECT)) {
                this.connectCallback = null;
                this.bluetoothSerialService.stop();
                callbackContext.success();
            } else if (str.equals(WRITE)) {
                this.bluetoothSerialService.write(cordovaArgs.getArrayBuffer(0));
                callbackContext.success();
            } else if (str.equals(AVAILABLE)) {
                callbackContext.success(available());
            } else if (str.equals(READ)) {
                callbackContext.success(read());
            } else if (str.equals(READ_UNTIL)) {
                callbackContext.success(readUntil(cordovaArgs.getString(0)));
            } else if (str.equals(SUBSCRIBE)) {
                this.delimiter = cordovaArgs.getString(0);
                this.dataAvailableCallback = callbackContext;
                PluginResult pluginResult = new PluginResult(PluginResult.Status.NO_RESULT);
                pluginResult.setKeepCallback(true);
                callbackContext.sendPluginResult(pluginResult);
            } else if (str.equals(UNSUBSCRIBE)) {
                this.delimiter = null;
                this.dataAvailableCallback.sendPluginResult(new PluginResult(PluginResult.Status.NO_RESULT));
                this.dataAvailableCallback = null;
                callbackContext.success();
            } else if (str.equals(SUBSCRIBE_RAW)) {
                this.rawDataAvailableCallback = callbackContext;
                PluginResult pluginResult2 = new PluginResult(PluginResult.Status.NO_RESULT);
                pluginResult2.setKeepCallback(true);
                callbackContext.sendPluginResult(pluginResult2);
            } else if (str.equals(UNSUBSCRIBE_RAW)) {
                this.rawDataAvailableCallback = null;
                callbackContext.success();
            } else if (str.equals(IS_ENABLED)) {
                if (this.bluetoothAdapter.isEnabled()) {
                    callbackContext.success();
                } else {
                    callbackContext.error("Bluetooth is disabled.");
                }
            } else if (str.equals(IS_CONNECTED)) {
                if (this.bluetoothSerialService.getState() == 3) {
                    callbackContext.success();
                } else {
                    callbackContext.error("Not connected.");
                }
            } else if (str.equals(CLEAR)) {
                this.buffer.setLength(0);
                callbackContext.success();
            } else if (str.equals(SETTINGS)) {
                this.cordova.getActivity().startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
                callbackContext.success();
            } else if (str.equals(ENABLE)) {
                if (Build.VERSION.SDK_INT >= 31) {
                    if (this.cordova.hasPermission(BLUETOOTH_SCAN) && this.cordova.hasPermission(BLUETOOTH_CONNECT)) {
                        this.enableBluetoothCallback = callbackContext;
                        this.cordova.startActivityForResult(this, new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1);
                    } else {
                        if (!this.cordova.hasPermission(BLUETOOTH_CONNECT)) {
                            this.permissionGrantedExecuteAction = str;
                            this.permissionGrantedExecuteArgs = cordovaArgs;
                            this.permissionCallbackContext = callbackContext;
                            this.cordova.requestPermission(this, 3, BLUETOOTH_CONNECT);
                        } else if (!this.cordova.hasPermission(BLUETOOTH_SCAN)) {
                            this.permissionGrantedExecuteAction = str;
                            this.permissionGrantedExecuteArgs = cordovaArgs;
                            this.permissionCallbackContext = callbackContext;
                            this.cordova.requestPermission(this, 4, BLUETOOTH_SCAN);
                        }
                        z3 = false;
                    }
                } else {
                    this.enableBluetoothCallback = callbackContext;
                    this.cordova.startActivityForResult(this, new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1);
                }
            } else if (str.equals(DISCOVER_UNPAIRED)) {
                if (Build.VERSION.SDK_INT >= 31) {
                    try {
                        z2 = cordovaArgs.getBoolean(0);
                    } catch (Exception unused) {
                        z2 = false;
                    }
                    if ((!z2 || (this.cordova.hasPermission(ACCESS_FINE_LOCATION) && z2)) && this.cordova.hasPermission(BLUETOOTH_SCAN) && this.cordova.hasPermission(BLUETOOTH_CONNECT)) {
                        discoverUnpairedDevices(callbackContext);
                    } else {
                        if (z2 && !this.cordova.hasPermission(ACCESS_FINE_LOCATION)) {
                            this.permissionGrantedExecuteAction = str;
                            this.permissionGrantedExecuteArgs = cordovaArgs;
                            this.permissionCallbackContext = callbackContext;
                            this.cordova.requestPermission(this, 6, ACCESS_FINE_LOCATION);
                        } else if (!this.cordova.hasPermission(BLUETOOTH_CONNECT)) {
                            this.permissionGrantedExecuteAction = str;
                            this.permissionGrantedExecuteArgs = cordovaArgs;
                            this.permissionCallbackContext = callbackContext;
                            this.cordova.requestPermission(this, 3, BLUETOOTH_CONNECT);
                        } else if (!this.cordova.hasPermission(BLUETOOTH_SCAN)) {
                            this.permissionGrantedExecuteAction = str;
                            this.permissionGrantedExecuteArgs = cordovaArgs;
                            this.permissionCallbackContext = callbackContext;
                            this.cordova.requestPermission(this, 4, BLUETOOTH_SCAN);
                        }
                        z3 = z4;
                    }
                    z4 = true;
                    z3 = z4;
                } else if (this.cordova.hasPermission(ACCESS_COARSE_LOCATION)) {
                    discoverUnpairedDevices(callbackContext);
                } else {
                    this.permissionGrantedExecuteAction = str;
                    this.permissionGrantedExecuteArgs = cordovaArgs;
                    this.permissionCallbackContext = callbackContext;
                    this.cordova.requestPermission(this, 7, ACCESS_COARSE_LOCATION);
                    z3 = false;
                }
            } else if (str.equals(SET_DEVICE_DISCOVERED_LISTENER)) {
                this.deviceDiscoveredCallback = callbackContext;
            } else if (str.equals(CLEAR_DEVICE_DISCOVERED_LISTENER)) {
                this.deviceDiscoveredCallback = null;
            } else if (str.equals(SET_NAME)) {
                this.bluetoothAdapter.setName(cordovaArgs.getString(0));
                callbackContext.success();
            } else if (str.equals(SET_DISCOVERABLE)) {
                if (this.cordova.hasPermission(BLUETOOTH_ADVERTISE)) {
                    z = true;
                } else {
                    LOG.d("RP", "ask permission: advertise");
                    this.cordova.requestPermission(this, 5, BLUETOOTH_ADVERTISE);
                    z = false;
                }
                int i = cordovaArgs.getInt(0);
                Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_DISCOVERABLE");
                intent.putExtra("android.bluetooth.adapter.extra.DISCOVERABLE_DURATION", i);
                this.cordova.getActivity().startActivity(intent);
                z3 = z;
            }
            z4 = true;
        }
        if (z3) {
            this.permissionCallbackContext = null;
            this.permissionGrantedExecuteAction = null;
            this.permissionGrantedExecuteArgs = null;
        }
        return z4;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1) {
            if (i2 == -1) {
                Log.d(TAG, "User enabled Bluetooth");
                CallbackContext callbackContext = this.enableBluetoothCallback;
                if (callbackContext != null) {
                    callbackContext.success();
                }
            } else {
                Log.d(TAG, "User did *NOT* enable Bluetooth");
                CallbackContext callbackContext2 = this.enableBluetoothCallback;
                if (callbackContext2 != null) {
                    callbackContext2.error("User did not enable Bluetooth");
                }
            }
            this.enableBluetoothCallback = null;
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        super.onDestroy();
        BluetoothSerialService bluetoothSerialService = this.bluetoothSerialService;
        if (bluetoothSerialService != null) {
            bluetoothSerialService.stop();
        }
    }

    private void listBondedDevices(CallbackContext callbackContext) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<BluetoothDevice> it = this.bluetoothAdapter.getBondedDevices().iterator();
        while (it.hasNext()) {
            jSONArray.put(deviceToJSON(it.next()));
        }
        callbackContext.success(jSONArray);
    }

    private void discoverUnpairedDevices(final CallbackContext callbackContext) throws JSONException {
        final CallbackContext callbackContext2 = this.deviceDiscoveredCallback;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.megster.cordova.BluetoothSerial.1
            private JSONArray unpairedDevices = new JSONArray();

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                LOG.d(BluetoothSerial.TAG, "onReceive android.bluetooth.device.action.FOUND");
                if ("android.bluetooth.device.action.FOUND".equals(action)) {
                    try {
                        JSONObject deviceToJSON = BluetoothSerial.this.deviceToJSON((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"));
                        this.unpairedDevices.put(deviceToJSON);
                        if (callbackContext2 != null) {
                            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, deviceToJSON);
                            pluginResult.setKeepCallback(true);
                            callbackContext2.sendPluginResult(pluginResult);
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        Log.e(BluetoothSerial.TAG, "Problem converting device to JSON", e);
                        return;
                    }
                }
                if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
                    LOG.d(BluetoothSerial.TAG, "discovery started...");
                } else if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    LOG.d(BluetoothSerial.TAG, "Discovery finished!");
                    callbackContext.success(this.unpairedDevices);
                    BluetoothSerial.this.cordova.getActivity().unregisterReceiver(this);
                }
            }
        };
        AppCompatActivity activity = this.cordova.getActivity();
        activity.registerReceiver(broadcastReceiver, new IntentFilter("android.bluetooth.device.action.FOUND"));
        activity.registerReceiver(broadcastReceiver, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
        this.bluetoothAdapter.startDiscovery();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject deviceToJSON(BluetoothDevice bluetoothDevice) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", bluetoothDevice.getName());
        jSONObject.put(IntegrityManager.INTEGRITY_TYPE_ADDRESS, bluetoothDevice.getAddress());
        jSONObject.put("id", bluetoothDevice.getAddress());
        if (bluetoothDevice.getBluetoothClass() != null) {
            jSONObject.put("class", bluetoothDevice.getBluetoothClass().getDeviceClass());
        }
        return jSONObject;
    }

    private void connect(CordovaArgs cordovaArgs, boolean z, CallbackContext callbackContext) throws JSONException {
        String string = cordovaArgs.getString(0);
        BluetoothDevice remoteDevice = this.bluetoothAdapter.getRemoteDevice(string);
        if (remoteDevice != null) {
            this.connectCallback = callbackContext;
            this.bluetoothSerialService.connect(remoteDevice, z);
            this.buffer.setLength(0);
            PluginResult pluginResult = new PluginResult(PluginResult.Status.NO_RESULT);
            pluginResult.setKeepCallback(true);
            callbackContext.sendPluginResult(pluginResult);
            return;
        }
        callbackContext.error("Could not connect to " + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionLost(String str) {
        CallbackContext callbackContext = this.connectCallback;
        if (callbackContext != null) {
            callbackContext.error(str);
            this.connectCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionSuccess() {
        if (this.connectCallback != null) {
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK);
            pluginResult.setKeepCallback(true);
            this.connectCallback.sendPluginResult(pluginResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRawDataToSubscriber(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, bArr);
        pluginResult.setKeepCallback(true);
        this.rawDataAvailableCallback.sendPluginResult(pluginResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDataToSubscriber() {
        String readUntil = readUntil(this.delimiter);
        if (readUntil == null || readUntil.length() <= 0) {
            return;
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, readUntil);
        pluginResult.setKeepCallback(true);
        this.dataAvailableCallback.sendPluginResult(pluginResult);
        sendDataToSubscriber();
    }

    private int available() {
        return this.buffer.length();
    }

    private String read() {
        int length = this.buffer.length();
        String substring = this.buffer.substring(0, length);
        this.buffer.delete(0, length);
        return substring;
    }

    private String readUntil(String str) {
        int indexOf = this.buffer.indexOf(str, 0);
        if (indexOf <= -1) {
            return "";
        }
        String substring = this.buffer.substring(0, str.length() + indexOf);
        this.buffer.delete(0, indexOf + str.length());
        return substring;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        String str;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            String str2 = "";
            if (i2 >= length) {
                if (i == 3) {
                    str2 = "User *granted* connect permission";
                } else if (i == 4) {
                    str2 = "User *granted* scan permission";
                } else if (i == 5) {
                    str2 = "User *granted* advertise permission";
                } else if (i == 6) {
                    str2 = "User *granted* fine location permission";
                } else if (i == 7) {
                    str2 = "User *granted* coarse location permission";
                }
                LOG.d(TAG, str2);
                execute(this.permissionGrantedExecuteAction, this.permissionGrantedExecuteArgs, this.permissionCallbackContext);
                return;
            }
            if (iArr[i2] == -1) {
                if (i == 3) {
                    str2 = "User *rejected* connect permission";
                    str = "Connect permission is required.";
                } else if (i == 4) {
                    str2 = "User *rejected* scan permission";
                    str = "Scan permission is required.";
                } else if (i == 5) {
                    str2 = "User *rejected* advertise permission";
                    str = "Advertise permission is required.";
                } else if (i == 6) {
                    str2 = "User *rejected* fine location permission";
                    str = "Fine location permission is required.";
                } else if (i != 7) {
                    str = "";
                } else {
                    str2 = "User *rejected* coarse location permission";
                    str = "Coarse location permission is required.";
                }
                LOG.d(TAG, str2);
                this.permissionCallbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, str));
                return;
            }
            i2++;
        }
    }
}
