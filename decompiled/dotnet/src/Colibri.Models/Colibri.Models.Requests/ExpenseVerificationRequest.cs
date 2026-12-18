using System;

namespace Colibri.Models.Requests;

public class ExpenseVerificationRequest
{
	public string? FileName { get; set; }

	public byte[]? FileData { get; set; }

	public string? ContentType { get; set; }

	public string? Base64File { get; set; }

	public string? AccountNumber { get; set; }

	public long? ProcessorTransactionId { get; set; }

	public DateTime? Date { get; set; }

	public decimal? Amount { get; set; }
}
