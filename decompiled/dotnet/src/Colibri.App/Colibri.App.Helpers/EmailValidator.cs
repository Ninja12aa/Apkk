using System;
using System.Text.RegularExpressions;

namespace Colibri.App.Helpers;

public static class EmailValidator
{
	public static bool ValidEmail(string email)
	{
		if (string.IsNullOrEmpty(email))
		{
			return false;
		}
		string text = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		Regex regex = new Regex(text, RegexOptions.NonBacktracking);
		Match match = regex.Match(email);
		return match.Success;
	}

	public static string MaskEmail(string email, string character = "*")
	{
		if (string.IsNullOrEmpty(email))
		{
			return string.Empty;
		}
		char[] array = new char[1] { Convert.ToChar("@") };
		string[] array2 = email.Trim().Split(array);
		string text;
		string text2;
		string text3;
		if (array2[0].Length <= 4)
		{
			text = array2[0];
			text2 = "";
			text3 = "";
		}
		else
		{
			text = array2[0].Substring(0, 1);
			text3 = array2[0].Substring(array2[0].Length - 3, 3);
			text2 = new string(character[0], 4);
		}
		return $"{text}{text2}{text3}{array[0]}{array2[1]}";
	}
}
