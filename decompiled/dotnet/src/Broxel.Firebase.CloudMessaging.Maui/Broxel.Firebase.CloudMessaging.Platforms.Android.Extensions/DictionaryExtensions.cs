using System;
using System.Collections.Generic;
using System.Linq;
using Android.OS;

namespace Broxel.Firebase.CloudMessaging.Platforms.Android.Extensions;

public static class DictionaryExtensions
{
	public static Bundle ToBundle(this IDictionary<string, string> dictionary)
	{
		Bundle bundle = new Bundle();
		dictionary.ToList().ForEach((KeyValuePair<string, string> x) =>
		{
			bundle.Put(x.Key, x.Value);
		});
		return bundle;
	}

	private static void Put(this Bundle bundle, string key, object? value)
	{
		if (!(value is bool flag))
		{
			if (!(value is char c))
			{
				if (!(value is double num))
				{
					if (!(value is float num2))
					{
						if (!(value is long num3))
						{
							if (!(value is int num4))
							{
								if (!(value is short num5))
								{
									if (value is string text)
									{
										bundle.PutString(key, text);
										return;
									}
									if (value != null)
									{
										throw new ArgumentException($"Cannot put object of type {value.GetType()} into {"Bundle"}");
									}
									bundle.PutString(key, null);
								}
								else
								{
									bundle.PutShort(key, num5);
								}
							}
							else
							{
								bundle.PutInt(key, num4);
							}
						}
						else
						{
							bundle.PutLong(key, num3);
						}
					}
					else
					{
						bundle.PutFloat(key, num2);
					}
				}
				else
				{
					bundle.PutDouble(key, num);
				}
			}
			else
			{
				bundle.PutChar(key, c);
			}
		}
		else
		{
			bundle.PutBoolean(key, flag);
		}
	}

	public static Dictionary<string, string?>? ToDictionary(this Bundle? bundle)
	{
		if (bundle == null)
		{
			return null;
		}
		Dictionary<string, string> dictionary = new Dictionary<string, string>();
		ICollection<string> collection = bundle.KeySet();
		if (collection == null)
		{
			return dictionary;
		}
		foreach (string item in collection)
		{
			dictionary[item] = bundle.GetString(item);
		}
		return dictionary;
	}
}
