import java.util.Locale;

class Badge {
    public String print(Integer id, String name, String department) {
        String idPart = id == null ? "" : "[" + id + "] - ";
        String departmentPart = department == null
                ? "OWNER"
                : department.toUpperCase(Locale.ROOT);

        return idPart + name + " - " + departmentPart;
    }
}
