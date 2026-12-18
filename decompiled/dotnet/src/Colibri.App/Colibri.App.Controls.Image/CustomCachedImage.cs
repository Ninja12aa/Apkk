using System;
using FFImageLoading.Maui;

namespace Colibri.App.Controls.Image;

public class CustomCachedImage : CachedImage
{
	public CustomCachedImage()
	{
		CacheDuration = TimeSpan.FromDays(3);
		RetryCount = 3;
		RetryDelay = 500;
	}
}
