import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Slf4j
@ToString
public class RpcRequest implements Serializable {
    private static final long serialVersionUID=1L;

    private String requestId;
    private String interfaceName;
    private String methodName;
    private  Class<?>[] paramTypes;
    private Object[] parameters;
}
