package in.trois.stock.auth.lib.service.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DropdownPayload<T> implements Serializable {

	private T id;

	private String name;
}
