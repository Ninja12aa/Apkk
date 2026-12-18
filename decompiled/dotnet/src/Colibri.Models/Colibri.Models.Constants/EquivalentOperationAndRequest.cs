using System;
using System.Collections.Generic;
using Colibri.Models.Enums;
using Colibri.Models.Requests;
using Colibri.Models.Responses;

namespace Colibri.Models.Constants;

public class EquivalentOperationAndRequest
{
	public static readonly Dictionary<OperationType, Type> OperationsRequest = new Dictionary<OperationType, Type>
	{
		{
			OperationType.GetBalance,
			typeof(GetBalanceRequest)
		},
		{
			OperationType.GetAccounts,
			typeof(GetAccountsRequest)
		},
		{
			OperationType.GetAccount,
			typeof(GetAccountRequest)
		},
		{
			OperationType.GetMovements,
			typeof(GetMovementsRequest)
		},
		{
			OperationType.CreateAccount,
			typeof(CreateAccountRequest)
		},
		{
			OperationType.GetCards,
			typeof(GetCardRequest)
		}
	};

	public static readonly Dictionary<OperationType, Type> OperationsResponse = new Dictionary<OperationType, Type>
	{
		{
			OperationType.GetBalance,
			typeof(GetBalanceResponse)
		},
		{
			OperationType.GetAccounts,
			typeof(GetAccountsResponse)
		},
		{
			OperationType.GetAccount,
			typeof(GetAccountResponse)
		},
		{
			OperationType.GetMovements,
			typeof(GetMovementsResponse)
		},
		{
			OperationType.CreateAccount,
			typeof(CreateAccountResponse)
		},
		{
			OperationType.GetCards,
			typeof(GetCardResponse)
		},
		{
			OperationType.GetCurrentDayMovements,
			typeof(GetMovementsResponse)
		}
	};
}
