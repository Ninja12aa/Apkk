using System;

namespace Colibri.Models.Responses;

public class GetUserTransferResponse
{
	public long UserTransferID { get; set; }

	public string DestinationAccountNumber { get; set; }

	public string Alias { get; set; }

	public DateTime EntryDate { get; set; }

	public bool StatusUser { get; set; }

	public string UserID { get; set; }
}
