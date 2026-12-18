using System.Collections.Generic;

namespace Colibri.App.Models.ColibriClient;

public class DataColibri<T>
{
	public bool Success { get; set; }

	public IEnumerable<ErrorColibri> Errors { get; set; }

	public T Data { get; set; }
}
