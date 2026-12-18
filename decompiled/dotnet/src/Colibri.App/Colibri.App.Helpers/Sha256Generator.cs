using System;
using System.Security.Cryptography;
using System.Text;

namespace Colibri.App.Helpers;

public static class Sha256Generator
{
	public static string Sha256Hex(string value)
	{
		byte[] bytes = Encoding.UTF8.GetBytes(value ?? string.Empty);
		byte[] inArray = SHA256.HashData(bytes);
		return Convert.ToHexString(inArray).ToLowerInvariant();
	}
}
