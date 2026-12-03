use aoc_lib::load_input;

lazy_static::lazy_static! {
    static ref COUNTS: std::collections::HashMap<i32, i32> = {
        let mut counts = std::collections::HashMap::<i32, i32>::new();
        let input = load_input(&"input/1.txt")
            .iter()
            .map(|l| l.parse().unwrap())
            .collect::<Vec<i32>>();

        input.iter().for_each(|i| {
            *counts.entry(*i).or_insert(0) += 1;
        });

        counts
    };
}

fn product_of_3(f: fn(&(&i32, &i32)) -> i32) -> i32 {
    let mut entries = COUNTS.iter().collect::<Vec<_>>();
    let (top3, _, _) = entries.select_nth_unstable_by_key(3, f);
    top3.iter().take(3).map(|&(id, _)| id).product::<i32>()
}

pub fn part1() -> String {
    let product = product_of_3(|&(_, count)| -(*count));
    return product.to_string();
}

pub fn part2() -> String {
    let product = product_of_3(|&(_, count)| *count);
    return product.to_string();
}
