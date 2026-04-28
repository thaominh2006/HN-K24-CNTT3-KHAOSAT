package ra.edu.hnk24cntt3khaosat.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalDate;

@Entity
@Table(name = "artifacts")
public class Artifact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên hiện vật không được để trống!")
    @Size(min = 5, max = 150, message = "Tên hiện vật phải từ 5 đến 150 ký tự!")
    @Column(nullable = false, length = 150)
    private String name;

    @NotBlank(message = "Nguồn gốc không được để trống")
    @Pattern(regexp = "^\\S+$", message = "Nguồn gốc không được chứa khoảng trắng")
    @Column(nullable = false)
    private String origin;

    @NotNull(message = "Ngày tiếp nhận không được để trống")
    @PastOrPresent(message = "Ngày tiếp nhận không được là ngày trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate date;

    public Artifact() {
    }

    public Artifact(String name, String origin, LocalDate date) {
        this.name = name;
        this.origin = origin;
        this.date = date;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getOrigin() {
        return origin;
    }
    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
