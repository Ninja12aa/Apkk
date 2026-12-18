using System;
using Newtonsoft.Json;

namespace Colibri.App.Helpers;

public static class JsonValidator
{
	public static bool IsValidJson<T>(string strInput)
	{
		strInput = strInput.Trim();
		if ((strInput.StartsWith('{') && strInput.EndsWith('}')) || (strInput.StartsWith('[') && strInput.EndsWith(']')))
		{
			try
			{
				JsonConvert.DeserializeObject<T>(strInput);
				return true;
			}
			catch (JsonReaderException)
			{
				return false;
			}
			catch (Exception)
			{
				return false;
			}
		}
		return false;
	}
}
