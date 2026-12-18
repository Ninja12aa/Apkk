using System;
using System.Collections.Generic;
using System.Linq;
using Android.OS;

namespace Broxel.Firebase.Analytics.Platforms.Android.Extensions;

public static class DictionaryExtensions
{
	public static Bundle ToBundle(this IDictionary<string, object> dictionary)
	{
		Bundle bundle = new Bundle();
		dictionary.ToList().ForEach((KeyValuePair<string, object> x) =>
		{
			bundle.Put(x.Key, x.Value);
		});
		return bundle;
	}

	private static void Put(this Bundle @this, string key, object value)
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
									if (!(value is string text))
									{
										if (!(value is IDictionary<string, object> dictionary))
										{
											if (value is IEnumerable<IDictionary<string, object>> enumerable)
											{
												IParcelable[] array = enumerable.Select((IDictionary<string, object> d) => d.ToBundle()).ToArray();
												@this.PutParcelableArray(key, array);
												return;
											}
											if (value != null)
											{
												throw new ArgumentException($"Couldn't put object of type {value.GetType()} into {"Bundle"}");
											}
											@this.PutString(key, null);
										}
										else
										{
											@this.PutBundle(key, dictionary.ToBundle());
										}
									}
									else
									{
										@this.PutString(key, text);
									}
								}
								else
								{
									@this.PutShort(key, num5);
								}
							}
							else
							{
								@this.PutInt(key, num4);
							}
						}
						else
						{
							@this.PutLong(key, num3);
						}
					}
					else
					{
						@this.PutFloat(key, num2);
					}
				}
				else
				{
					@this.PutDouble(key, num);
				}
			}
			else
			{
				@this.PutChar(key, c);
			}
		}
		else
		{
			@this.PutBoolean(key, flag);
		}
	}
}
