const nums = [1, 2, 3] // const can't reassign; let can
const double = x => x * 2 // arrow function = Python lambda
nums.map(double) // [2, 4, 6] like list comprehenstion
nums.filter(n => n > 1) // [2, 3]
const_name = "daily_prices"
'/api/workflows/${name}' // template string = Python f-string
const wf = { name: "daily", status: "ok"} // object = Python dict
const { status } = wf // destructuring pulls out wf.status
const updated = { ...wf, status: "failed"} // spread: copy + change, wf untouched
1 == "1" // true (loose, avoid)
1 === "1" // false (strict, always use)

