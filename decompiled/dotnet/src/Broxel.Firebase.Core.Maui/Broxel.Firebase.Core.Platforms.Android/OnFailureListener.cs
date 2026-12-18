using System;
using Android.Gms.Tasks;
using Android.Runtime;
using Java.Interop;
using Java.Lang;

namespace Broxel.Firebase.Core.Platforms.Android;

public sealed class OnFailureListener : Java.Lang.Object, IOnFailureListener, IJavaObject, IDisposable, IJavaPeerable
{
	private readonly Action<Java.Lang.Exception> _action;

	public OnFailureListener(Action<Java.Lang.Exception> action)
	{
		_action = action;
	}

	public void OnFailure(Java.Lang.Exception e)
	{
		_action(e);
	}
}
