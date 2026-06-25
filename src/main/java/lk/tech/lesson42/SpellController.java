package lk.tech.lesson42;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spells")
@RequiredArgsConstructor
public class SpellController {

    private final SpellService spellService;

    @GetMapping
    public Page<SpellEntity> findAll(@PageableDefault Pageable pageable){
        return spellService.findAll(pageable);
    }

//    @GetMapping("http://localhost:8080/users/{userId}/posts/{postId}")
//    List<Object> findPostByUserIdAndPostId(@PathVariable Long userId, @PathVariable Long postId){
//
//    }
//    @GetMapping
//    public Page<SpellEntity> findAll(
//            @RequestParam(defaultValue = "0", required = false) int page,
//            @RequestParam(defaultValue = "2", required = false) int size
//    ){
//        return spellService.findAll(page, size);
//    }

//    @GetMapping
//    public List<SpellEntity> findAllByElement(@RequestParam int page, @RequestParam int size){
//        return spellService.findAll(page, size);
//    }
}
