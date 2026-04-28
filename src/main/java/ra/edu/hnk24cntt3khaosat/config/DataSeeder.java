package ra.edu.hnk24cntt3khaosat.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ra.edu.hnk24cntt3khaosat.entity.Artifact;
import ra.edu.hnk24cntt3khaosat.repository.ArtifactRepository;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired
    private ArtifactRepository artifactRepository;

    @Override
    public void run(String... args) throws Exception {
        if (artifactRepository.count() == 0) {
            artifactRepository.save(new Artifact("Tượng Phật A Di Đà", "ChuaButThap-BacNinh", LocalDate.of(2020, 5, 10)));
            artifactRepository.save(new Artifact("Ấn vàng Hoàng đế chi bảo", "HoangThanhThangLong", LocalDate.of(2019, 8, 15)));
            artifactRepository.save(new Artifact("Bình gốm hoa nâu", "DenHung-PhuTho", LocalDate.of(2021, 3, 20)));
            artifactRepository.save(new Artifact("Trống đồng Đông Sơn", "ThanhHoa", LocalDate.of(2018, 11, 5)));
            artifactRepository.save(new Artifact("Tượng Quan Âm nghìn tay", "ChuaButThap-BacNinh", LocalDate.of(2020, 7, 12)));
            artifactRepository.save(new Artifact("Bát men ngọc", "LangGomBatTrang", LocalDate.of(2022, 1, 18)));
            artifactRepository.save(new Artifact("Dao găm đồng", "DiChiVanHoaDongSon", LocalDate.of(2019, 9, 25)));
            artifactRepository.save(new Artifact("Mũi tên đồng", "CoLoa-DongAnh", LocalDate.of(2021, 6, 30)));
            artifactRepository.save(new Artifact("Thạp đồng", "VietKhe-HaiPhong", LocalDate.of(2020, 4, 8)));
            artifactRepository.save(new Artifact("Cụ Rùa", "VanMieuQuocTuGiam", LocalDate.of(2022, 2, 14)));
        }
    }
}
