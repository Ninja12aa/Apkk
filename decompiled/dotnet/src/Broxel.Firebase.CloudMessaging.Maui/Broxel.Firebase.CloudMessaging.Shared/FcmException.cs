using Broxel.Firebase.Core.Shared.Exceptions;

namespace Broxel.Firebase.CloudMessaging.Shared;

public sealed class FcmException : FirebaseException
{
	public FcmException(string message)
		: base(message)
	{
	}
}
