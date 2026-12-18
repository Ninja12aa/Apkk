namespace Colibri.App.AppServices.Contracts;

public interface ICryptSecurityService
{
	string Encrypt(string plainText);

	string Decrypt(string cipherText);
}
