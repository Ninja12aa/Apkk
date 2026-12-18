using System.Linq;

namespace Colibri.App.Helpers;

public static class StringFormatter
{
	public static string StringAllMasked(string text)
	{
		return new string((from s in text.Trim()
			select '*').ToArray());
	}
}
