using System;

namespace Broxel.Firebase.CloudMessaging.Shared.EventArgs;

public sealed class FcmTokenChangedEventArgs : System.EventArgs
{
	public string Token { get; }

	public FcmTokenChangedEventArgs(string token)
	{
		Token = token;
	}
}
