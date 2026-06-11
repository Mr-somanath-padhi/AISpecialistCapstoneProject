// @ExtendWith(MockitoExtension.class)
// class BookServiceTest {

//     @InjectMocks
//     private BookService service;

//     @Mock
//     private BookRepository repository;

//     @Test
//     void shouldReturnBooks() {

//         when(repository.findAll())
//                 .thenReturn(
//                         List.of(
//                                 Book.builder()
//                                         .id(1L)
//                                         .title("Spring")
//                                         .build()
//                         )
//                 );

//         List<BookResponse> books =
//                 service.getAllBooks();

//         assertEquals(
//                 1,
//                 books.size()
//         );
//     }
// }