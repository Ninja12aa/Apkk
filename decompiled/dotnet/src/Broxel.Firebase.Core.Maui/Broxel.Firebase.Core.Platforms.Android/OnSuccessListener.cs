using System;
using Android.Gms.Tasks;
using Android.Runtime;
using Java.Interop;
using Java.Lang;

namespace Broxel.Firebase.Core.Platforms.Android;

public sealed class OnSuccessListener : Java.Lang.Object, IOnSuccessListener, IJavaObject, IDisposable, IJavaPeerable
{
	private readonly Action<Java.Lang.Object> _action;

	public OnSuccessListener(Action<Java.Lang.Object> action)
	{
		_action = action;
	}

	public void OnSuccess(Java.Lang.Object result)
	{
		_action(result);
	}
}
