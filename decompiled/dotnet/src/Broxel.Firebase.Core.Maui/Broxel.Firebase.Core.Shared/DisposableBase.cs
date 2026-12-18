using System;

namespace Broxel.Firebase.Core.Shared;

public abstract class DisposableBase : IDisposable
{
	private bool _disposed;

	public void Dispose()
	{
		Dispose(disposing: true);
		GC.SuppressFinalize(this);
	}

	protected virtual void Dispose(bool disposing)
	{
		if (!_disposed)
		{
			_disposed = true;
		}
	}

	~DisposableBase()
	{
		Dispose(disposing: false);
	}
}
