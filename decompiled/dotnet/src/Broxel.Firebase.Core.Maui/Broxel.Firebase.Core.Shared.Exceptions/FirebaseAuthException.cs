using System;

namespace Broxel.Firebase.Core.Shared.Exceptions;

public sealed class FirebaseAuthException : FirebaseException
{
	public FirebaseAuthError Reason { get; }

	public FirebaseAuthException(FirebaseAuthError reason)
	{
		Reason = reason;
	}

	public FirebaseAuthException(FirebaseAuthError reason, string message)
		: base(message)
	{
		Reason = reason;
	}

	public FirebaseAuthException(FirebaseAuthError reason, string message, Exception inner)
		: base(message, inner)
	{
		Reason = reason;
	}
}
