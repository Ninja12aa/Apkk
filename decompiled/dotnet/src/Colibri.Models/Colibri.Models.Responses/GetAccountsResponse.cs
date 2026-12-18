using System.Collections.Generic;
using Colibri.Models.Models.Accounts;

namespace Colibri.Models.Responses;

public class GetAccountsResponse
{
	public List<Account> Accounts { get; set; }
}
