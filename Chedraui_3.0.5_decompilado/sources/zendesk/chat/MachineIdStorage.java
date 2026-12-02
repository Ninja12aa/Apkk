package zendesk.chat;

/* loaded from: classes3.dex */
public interface MachineIdStorage {
    void clearMachineId();

    String loadMachineId();

    void saveMachineId(String str);

    /* loaded from: classes3.dex */
    public static class InMemory implements MachineIdStorage {
        private String machineId = null;

        @Override // zendesk.chat.MachineIdStorage
        public void saveMachineId(String str) {
            this.machineId = str;
        }

        @Override // zendesk.chat.MachineIdStorage
        public String loadMachineId() {
            return this.machineId;
        }

        @Override // zendesk.chat.MachineIdStorage
        public void clearMachineId() {
            this.machineId = null;
        }
    }
}
