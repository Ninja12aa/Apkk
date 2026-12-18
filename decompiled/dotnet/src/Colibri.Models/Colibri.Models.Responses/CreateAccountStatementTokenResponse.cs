using System;

namespace Colibri.Models.Responses;

public class CreateAccountStatementTokenResponse
{
	public string Token { get; set; } = string.Empty;

	public DateTime ExpiresAtUtc { get; set; }
}
