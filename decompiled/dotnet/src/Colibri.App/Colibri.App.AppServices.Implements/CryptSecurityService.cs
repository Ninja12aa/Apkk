using System;
using System.IO;
using System.Security.Cryptography;
using System.Text;
using Colibri.App.AppServices.Contracts;

namespace Colibri.App.AppServices.Implements;

public class CryptSecurityService : ICryptSecurityService
{
	private readonly byte[] _aesKey;

	private readonly byte[] _aesIv;

	public CryptSecurityService(string key, string iv)
	{
		if (key.Length != 32)
		{
			throw new ArgumentException("La clave debe tener 32 caracteres.");
		}
		if (iv.Length != 16)
		{
			throw new ArgumentException("El IV debe tener 16 caracteres.");
		}
		_aesKey = Encoding.UTF8.GetBytes(key);
		_aesIv = Encoding.UTF8.GetBytes(iv);
	}

	public string Encrypt(string text)
	{
		if (string.IsNullOrEmpty(text))
		{
			throw new ArgumentException("El texto a cifrar no puede estar vacío o nulo.");
		}
		using Aes aes = Aes.Create();
		aes.Key = _aesKey;
		aes.IV = _aesIv;
		ICryptoTransform cryptoTransform = aes.CreateEncryptor(aes.Key, aes.IV);
		using MemoryStream memoryStream = new MemoryStream();
		using (CryptoStream cryptoStream = new CryptoStream(memoryStream, cryptoTransform, CryptoStreamMode.Write))
		{
			using StreamWriter streamWriter = new StreamWriter(cryptoStream);
			streamWriter.Write(text);
		}
		return Convert.ToBase64String(memoryStream.ToArray());
	}

	public string Decrypt(string cipherText)
	{
		if (string.IsNullOrEmpty(cipherText))
		{
			throw new ArgumentException("El texto cifrado no puede ser nulo o vacío.");
		}
		using Aes aes = Aes.Create();
		aes.Key = _aesKey;
		aes.IV = _aesIv;
		ICryptoTransform cryptoTransform = aes.CreateDecryptor(aes.Key, aes.IV);
		using MemoryStream memoryStream = new MemoryStream(Convert.FromBase64String(cipherText));
		using CryptoStream cryptoStream = new CryptoStream(memoryStream, cryptoTransform, CryptoStreamMode.Read);
		using StreamReader streamReader = new StreamReader(cryptoStream);
		return streamReader.ReadToEnd();
	}
}
