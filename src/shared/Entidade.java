package shared;

import java.util.Objects;
import java.util.UUID;

public abstract class Entidade {

    public final UUID id;

    protected Entidade(UUID id) {
        this.id = id != null ? id : UUID.randomUUID();
    }

    public final boolean notEquals(Object other) {
        return !this.equals(other);
    }

    public UUID getId() {
        return id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Entidade other = (Entidade) obj;
        return Objects.equals(id, other.id);
    }
    
    
}
