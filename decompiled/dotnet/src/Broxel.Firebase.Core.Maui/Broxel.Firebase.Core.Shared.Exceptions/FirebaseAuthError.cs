namespace Broxel.Firebase.Core.Shared.Exceptions;

public enum FirebaseAuthError
{
	Undefined,
	InvalidEmail,
	WrongPassword,
	WeakPassword,
	EmailAlreadyInUse,
	UserNotFound,
	UserTokenExpired,
	InvalidCredential,
	UserDisabled,
	AccountExistsWithDifferentCredential
}
