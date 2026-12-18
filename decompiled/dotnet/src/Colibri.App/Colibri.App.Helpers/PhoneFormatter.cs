namespace Colibri.App.Helpers;

public static class PhoneFormatter
{
	public static string MaskPhone(string phone, string character = "*")
	{
		if (string.IsNullOrEmpty(phone))
		{
			return string.Empty;
		}
		if (phone.Length <= 2)
		{
			return phone;
		}
		string text = new string(character[0], phone.Length - 2);
		string text2 = phone.Substring(phone.Length - 2, 2);
		return text + text2;
	}
}
