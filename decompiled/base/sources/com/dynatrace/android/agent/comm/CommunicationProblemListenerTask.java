package com.dynatrace.android.agent.comm;

/* loaded from: classes.dex */
public class CommunicationProblemListenerTask implements Runnable {
    private CommunicationProblemListener communicationProblemListener;
    private Throwable throwable;

    public CommunicationProblemListenerTask(CommunicationProblemListener communicationProblemListener, Throwable th) {
        this.communicationProblemListener = communicationProblemListener;
        this.throwable = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable th = this.throwable;
        if (th instanceof InvalidResponseException) {
            HttpResponse response = ((InvalidResponseException) th).getResponse();
            this.communicationProblemListener.onFailure(response.responseCode, response.responseMessage, response.body);
        } else {
            this.communicationProblemListener.onError(th);
        }
    }
}
