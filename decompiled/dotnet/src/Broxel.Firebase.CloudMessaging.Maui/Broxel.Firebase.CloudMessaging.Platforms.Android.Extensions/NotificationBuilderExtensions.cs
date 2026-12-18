using System;
using Android.Graphics;
using AndroidX.Core.App;
using Broxel.Firebase.CloudMessaging.Shared;
using Broxel.Firebase.Core.Shared.Exceptions;
using Java.Net;

namespace Broxel.Firebase.CloudMessaging.Platforms.Android.Extensions;

public static class NotificationBuilderExtensions
{
	public static NotificationCompat.Builder TrySetBigPictureStyle(this NotificationCompat.Builder @this, FcmNotification notification)
	{
		try
		{
			if (Uri.IsWellFormedUriString(notification.ImageUrl, UriKind.Absolute))
			{
				Bitmap bitmap = DecodeBitmap(notification.ImageUrl);
				return @this.SetLargeIcon(bitmap).SetStyle(new NotificationCompat.BigPictureStyle().BigPicture(bitmap).BigLargeIcon((Bitmap?)null));
			}
			return @this;
		}
		catch (Exception ex)
		{
			Console.WriteLine("[Broxel.Firebase]: Couldn't attach image to push notification: " + ex.Message);
			return @this;
		}
	}

	private static Bitmap? DecodeBitmap(string url)
	{
		return DecodeBitmap(new URL(url).OpenConnection() ?? throw new FirebaseException("Couldn't open connection to url: " + url));
	}

	private static Bitmap? DecodeBitmap(URLConnection connection)
	{
		connection.DoInput = true;
		connection.Connect();
		Bitmap? result = BitmapFactory.DecodeStream(connection.InputStream);
		connection.Dispose();
		return result;
	}
}
