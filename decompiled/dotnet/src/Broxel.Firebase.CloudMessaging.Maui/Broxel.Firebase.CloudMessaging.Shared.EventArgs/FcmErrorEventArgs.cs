using System;

namespace Broxel.Firebase.CloudMessaging.Shared.EventArgs;

public sealed class FcmErrorEventArgs : System.EventArgs
{
	public string Message { get; }

	public FcmErrorEventArgs(string message)
	{
		Message = message;
	}
}
