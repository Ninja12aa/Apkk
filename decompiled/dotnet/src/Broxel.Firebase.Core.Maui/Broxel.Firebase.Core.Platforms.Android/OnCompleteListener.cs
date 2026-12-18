using System;
using Android.Gms.Tasks;
using Android.Runtime;
using Java.Interop;
using Java.Lang;

namespace Broxel.Firebase.Core.Platforms.Android;

public class OnCompleteListener : Java.Lang.Object, IOnCompleteListener, IJavaObject, IDisposable, IJavaPeerable
{
	private readonly Action<Task> _action;

	public OnCompleteListener(Action<Task> action)
	{
		_action = action;
	}

	public void OnComplete(Task task)
	{
		_action?.Invoke(task);
	}
}
